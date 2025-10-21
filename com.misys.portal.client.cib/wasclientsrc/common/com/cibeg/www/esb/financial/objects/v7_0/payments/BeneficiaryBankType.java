/*
 * XML Type:  BeneficiaryBankType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments;


/**
 * An XML BeneficiaryBankType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public interface BeneficiaryBankType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BeneficiaryBankType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("beneficiarybanktype0b64type");
    
    /**
     * Gets the "BeneficiaryBankType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType.Enum getBeneficiaryBankType();
    
    /**
     * Gets (as xml) the "BeneficiaryBankType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType xgetBeneficiaryBankType();
    
    /**
     * True if has "BeneficiaryBankType" element
     */
    boolean isSetBeneficiaryBankType();
    
    /**
     * Sets the "BeneficiaryBankType" element
     */
    void setBeneficiaryBankType(com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType.Enum beneficiaryBankType);
    
    /**
     * Sets (as xml) the "BeneficiaryBankType" element
     */
    void xsetBeneficiaryBankType(com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType beneficiaryBankType);
    
    /**
     * Unsets the "BeneficiaryBankType" element
     */
    void unsetBeneficiaryBankType();
    
    /**
     * Gets array of all "BeneficiaryCustomerBank" elements
     */
    java.lang.String[] getBeneficiaryCustomerBankArray();
    
    /**
     * Gets ith "BeneficiaryCustomerBank" element
     */
    java.lang.String getBeneficiaryCustomerBankArray(int i);
    
    /**
     * Gets (as xml) array of all "BeneficiaryCustomerBank" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetBeneficiaryCustomerBankArray();
    
    /**
     * Gets (as xml) ith "BeneficiaryCustomerBank" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetBeneficiaryCustomerBankArray(int i);
    
    /**
     * Returns number of "BeneficiaryCustomerBank" element
     */
    int sizeOfBeneficiaryCustomerBankArray();
    
    /**
     * Sets array of all "BeneficiaryCustomerBank" element
     */
    void setBeneficiaryCustomerBankArray(java.lang.String[] beneficiaryCustomerBankArray);
    
    /**
     * Sets ith "BeneficiaryCustomerBank" element
     */
    void setBeneficiaryCustomerBankArray(int i, java.lang.String beneficiaryCustomerBank);
    
    /**
     * Sets (as xml) array of all "BeneficiaryCustomerBank" element
     */
    void xsetBeneficiaryCustomerBankArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] beneficiaryCustomerBankArray);
    
    /**
     * Sets (as xml) ith "BeneficiaryCustomerBank" element
     */
    void xsetBeneficiaryCustomerBankArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type beneficiaryCustomerBank);
    
    /**
     * Inserts the value as the ith "BeneficiaryCustomerBank" element
     */
    void insertBeneficiaryCustomerBank(int i, java.lang.String beneficiaryCustomerBank);
    
    /**
     * Appends the value as the last "BeneficiaryCustomerBank" element
     */
    void addBeneficiaryCustomerBank(java.lang.String beneficiaryCustomerBank);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BeneficiaryCustomerBank" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewBeneficiaryCustomerBank(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BeneficiaryCustomerBank" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewBeneficiaryCustomerBank();
    
    /**
     * Removes the ith "BeneficiaryCustomerBank" element
     */
    void removeBeneficiaryCustomerBank(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
