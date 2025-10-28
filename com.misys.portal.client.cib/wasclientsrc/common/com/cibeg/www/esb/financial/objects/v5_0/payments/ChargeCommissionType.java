/*
 * XML Type:  ChargeCommissionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments;


/**
 * An XML ChargeCommissionType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public interface ChargeCommissionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ChargeCommissionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("chargecommissiontype0c76type");
    
    /**
     * Gets the "CommissionCode" element
     */
    java.lang.String getCommissionCode();
    
    /**
     * Gets (as xml) the "CommissionCode" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type xgetCommissionCode();
    
    /**
     * True if has "CommissionCode" element
     */
    boolean isSetCommissionCode();
    
    /**
     * Sets the "CommissionCode" element
     */
    void setCommissionCode(java.lang.String commissionCode);
    
    /**
     * Sets (as xml) the "CommissionCode" element
     */
    void xsetCommissionCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type commissionCode);
    
    /**
     * Unsets the "CommissionCode" element
     */
    void unsetCommissionCode();
    
    /**
     * Gets array of all "CommissionType" elements
     */
    java.lang.String[] getCommissionTypeArray();
    
    /**
     * Gets ith "CommissionType" element
     */
    java.lang.String getCommissionTypeArray(int i);
    
    /**
     * Gets (as xml) array of all "CommissionType" elements
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type[] xgetCommissionTypeArray();
    
    /**
     * Gets (as xml) ith "CommissionType" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type xgetCommissionTypeArray(int i);
    
    /**
     * Returns number of "CommissionType" element
     */
    int sizeOfCommissionTypeArray();
    
    /**
     * Sets array of all "CommissionType" element
     */
    void setCommissionTypeArray(java.lang.String[] commissionTypeArray);
    
    /**
     * Sets ith "CommissionType" element
     */
    void setCommissionTypeArray(int i, java.lang.String commissionType);
    
    /**
     * Sets (as xml) array of all "CommissionType" element
     */
    void xsetCommissionTypeArray(com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type[] commissionTypeArray);
    
    /**
     * Sets (as xml) ith "CommissionType" element
     */
    void xsetCommissionTypeArray(int i, com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type commissionType);
    
    /**
     * Inserts the value as the ith "CommissionType" element
     */
    void insertCommissionType(int i, java.lang.String commissionType);
    
    /**
     * Appends the value as the last "CommissionType" element
     */
    void addCommissionType(java.lang.String commissionType);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommissionType" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type insertNewCommissionType(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommissionType" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type addNewCommissionType();
    
    /**
     * Removes the ith "CommissionType" element
     */
    void removeCommissionType(int i);
    
    /**
     * Gets array of all "CommissionAmt" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType[] getCommissionAmtArray();
    
    /**
     * Gets ith "CommissionAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getCommissionAmtArray(int i);
    
    /**
     * Returns number of "CommissionAmt" element
     */
    int sizeOfCommissionAmtArray();
    
    /**
     * Sets array of all "CommissionAmt" element
     */
    void setCommissionAmtArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType[] commissionAmtArray);
    
    /**
     * Sets ith "CommissionAmt" element
     */
    void setCommissionAmtArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType commissionAmt);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommissionAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType insertNewCommissionAmt(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommissionAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewCommissionAmt();
    
    /**
     * Removes the ith "CommissionAmt" element
     */
    void removeCommissionAmt(int i);
    
    /**
     * Gets the "CommissionFor" element
     */
    java.lang.String getCommissionFor();
    
    /**
     * Gets (as xml) the "CommissionFor" element
     */
    org.apache.xmlbeans.XmlString xgetCommissionFor();
    
    /**
     * True if has "CommissionFor" element
     */
    boolean isSetCommissionFor();
    
    /**
     * Sets the "CommissionFor" element
     */
    void setCommissionFor(java.lang.String commissionFor);
    
    /**
     * Sets (as xml) the "CommissionFor" element
     */
    void xsetCommissionFor(org.apache.xmlbeans.XmlString commissionFor);
    
    /**
     * Unsets the "CommissionFor" element
     */
    void unsetCommissionFor();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
