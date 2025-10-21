/*
 * XML Type:  RetrieveCorprateLoanFulfilmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans;


/**
 * An XML RetrieveCorprateLoanFulfilmentResponseType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans).
 *
 * This is a complex type.
 */
public interface RetrieveCorprateLoanFulfilmentResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrieveCorprateLoanFulfilmentResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("retrievecorprateloanfulfilmentresponsetype6397type");
    
    /**
     * Gets the "CreditProdInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType getCreditProdInfo();
    
    /**
     * True if has "CreditProdInfo" element
     */
    boolean isSetCreditProdInfo();
    
    /**
     * Sets the "CreditProdInfo" element
     */
    void setCreditProdInfo(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType creditProdInfo);
    
    /**
     * Appends and returns a new empty "CreditProdInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType addNewCreditProdInfo();
    
    /**
     * Unsets the "CreditProdInfo" element
     */
    void unsetCreditProdInfo();
    
    /**
     * Gets the "ScheduleInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType getScheduleInfo();
    
    /**
     * True if has "ScheduleInfo" element
     */
    boolean isSetScheduleInfo();
    
    /**
     * Sets the "ScheduleInfo" element
     */
    void setScheduleInfo(com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType scheduleInfo);
    
    /**
     * Appends and returns a new empty "ScheduleInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType addNewScheduleInfo();
    
    /**
     * Unsets the "ScheduleInfo" element
     */
    void unsetScheduleInfo();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.RetrieveCorprateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
