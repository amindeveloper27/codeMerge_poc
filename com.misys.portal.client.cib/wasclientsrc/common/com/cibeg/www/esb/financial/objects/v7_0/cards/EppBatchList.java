/*
 * XML Type:  EppBatchList
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML EppBatchList(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface EppBatchList extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EppBatchList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("eppbatchliste6f6type");
    
    /**
     * Gets the "BatchNum" element
     */
    java.lang.String getBatchNum();
    
    /**
     * Gets (as xml) the "BatchNum" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetBatchNum();
    
    /**
     * True if has "BatchNum" element
     */
    boolean isSetBatchNum();
    
    /**
     * Sets the "BatchNum" element
     */
    void setBatchNum(java.lang.String batchNum);
    
    /**
     * Sets (as xml) the "BatchNum" element
     */
    void xsetBatchNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type batchNum);
    
    /**
     * Unsets the "BatchNum" element
     */
    void unsetBatchNum();
    
    /**
     * Gets the "BatchSeq" element
     */
    java.lang.String getBatchSeq();
    
    /**
     * Gets (as xml) the "BatchSeq" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetBatchSeq();
    
    /**
     * True if has "BatchSeq" element
     */
    boolean isSetBatchSeq();
    
    /**
     * Sets the "BatchSeq" element
     */
    void setBatchSeq(java.lang.String batchSeq);
    
    /**
     * Sets (as xml) the "BatchSeq" element
     */
    void xsetBatchSeq(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type batchSeq);
    
    /**
     * Unsets the "BatchSeq" element
     */
    void unsetBatchSeq();
    
    /**
     * Gets the "PayNum" element
     */
    java.lang.String getPayNum();
    
    /**
     * Gets (as xml) the "PayNum" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetPayNum();
    
    /**
     * True if has "PayNum" element
     */
    boolean isSetPayNum();
    
    /**
     * Sets the "PayNum" element
     */
    void setPayNum(java.lang.String payNum);
    
    /**
     * Sets (as xml) the "PayNum" element
     */
    void xsetPayNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type payNum);
    
    /**
     * Unsets the "PayNum" element
     */
    void unsetPayNum();
    
    /**
     * Gets the "PaySeq" element
     */
    java.lang.String getPaySeq();
    
    /**
     * Gets (as xml) the "PaySeq" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetPaySeq();
    
    /**
     * True if has "PaySeq" element
     */
    boolean isSetPaySeq();
    
    /**
     * Sets the "PaySeq" element
     */
    void setPaySeq(java.lang.String paySeq);
    
    /**
     * Sets (as xml) the "PaySeq" element
     */
    void xsetPaySeq(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type paySeq);
    
    /**
     * Unsets the "PaySeq" element
     */
    void unsetPaySeq();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
