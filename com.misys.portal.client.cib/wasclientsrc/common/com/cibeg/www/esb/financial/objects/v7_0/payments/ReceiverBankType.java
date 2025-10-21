/*
 * XML Type:  ReceiverBankType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments;


/**
 * An XML ReceiverBankType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public interface ReceiverBankType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReceiverBankType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("receiverbanktype4c28type");
    
    /**
     * Gets array of all "ReceiverCorrespondentBank" elements
     */
    java.lang.String[] getReceiverCorrespondentBankArray();
    
    /**
     * Gets ith "ReceiverCorrespondentBank" element
     */
    java.lang.String getReceiverCorrespondentBankArray(int i);
    
    /**
     * Gets (as xml) array of all "ReceiverCorrespondentBank" elements
     */
    org.apache.xmlbeans.XmlString[] xgetReceiverCorrespondentBankArray();
    
    /**
     * Gets (as xml) ith "ReceiverCorrespondentBank" element
     */
    org.apache.xmlbeans.XmlString xgetReceiverCorrespondentBankArray(int i);
    
    /**
     * Returns number of "ReceiverCorrespondentBank" element
     */
    int sizeOfReceiverCorrespondentBankArray();
    
    /**
     * Sets array of all "ReceiverCorrespondentBank" element
     */
    void setReceiverCorrespondentBankArray(java.lang.String[] receiverCorrespondentBankArray);
    
    /**
     * Sets ith "ReceiverCorrespondentBank" element
     */
    void setReceiverCorrespondentBankArray(int i, java.lang.String receiverCorrespondentBank);
    
    /**
     * Sets (as xml) array of all "ReceiverCorrespondentBank" element
     */
    void xsetReceiverCorrespondentBankArray(org.apache.xmlbeans.XmlString[] receiverCorrespondentBankArray);
    
    /**
     * Sets (as xml) ith "ReceiverCorrespondentBank" element
     */
    void xsetReceiverCorrespondentBankArray(int i, org.apache.xmlbeans.XmlString receiverCorrespondentBank);
    
    /**
     * Inserts the value as the ith "ReceiverCorrespondentBank" element
     */
    void insertReceiverCorrespondentBank(int i, java.lang.String receiverCorrespondentBank);
    
    /**
     * Appends the value as the last "ReceiverCorrespondentBank" element
     */
    void addReceiverCorrespondentBank(java.lang.String receiverCorrespondentBank);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ReceiverCorrespondentBank" element
     */
    org.apache.xmlbeans.XmlString insertNewReceiverCorrespondentBank(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ReceiverCorrespondentBank" element
     */
    org.apache.xmlbeans.XmlString addNewReceiverCorrespondentBank();
    
    /**
     * Removes the ith "ReceiverCorrespondentBank" element
     */
    void removeReceiverCorrespondentBank(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
