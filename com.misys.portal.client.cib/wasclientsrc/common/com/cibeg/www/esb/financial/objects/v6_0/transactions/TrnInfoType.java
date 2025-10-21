/*
 * XML Type:  TrnInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.transactions;


/**
 * An XML TrnInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/transactions).
 *
 * This is a complex type.
 */
public interface TrnInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TrnInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("trninfotypea110type");
    
    /**
     * Gets the "TrnRef" element
     */
    java.lang.String getTrnRef();
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C25Type xgetTrnRef();
    
    /**
     * True if has "TrnRef" element
     */
    boolean isSetTrnRef();
    
    /**
     * Sets the "TrnRef" element
     */
    void setTrnRef(java.lang.String trnRef);
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    void xsetTrnRef(com.cibeg.www.esb.common.v6_0.simpletypes.C25Type trnRef);
    
    /**
     * Unsets the "TrnRef" element
     */
    void unsetTrnRef();
    
    /**
     * Gets the "TrnType" element
     */
    java.lang.String getTrnType();
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType xgetTrnType();
    
    /**
     * Sets the "TrnType" element
     */
    void setTrnType(java.lang.String trnType);
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    void xsetTrnType(com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType trnType);
    
    /**
     * Gets the "BookDt" element
     */
    java.util.Calendar getBookDt();
    
    /**
     * Gets (as xml) the "BookDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetBookDt();
    
    /**
     * True if has "BookDt" element
     */
    boolean isSetBookDt();
    
    /**
     * Sets the "BookDt" element
     */
    void setBookDt(java.util.Calendar bookDt);
    
    /**
     * Sets (as xml) the "BookDt" element
     */
    void xsetBookDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType bookDt);
    
    /**
     * Unsets the "BookDt" element
     */
    void unsetBookDt();
    
    /**
     * Gets the "ValueDt" element
     */
    java.util.Calendar getValueDt();
    
    /**
     * Gets (as xml) the "ValueDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetValueDt();
    
    /**
     * True if has "ValueDt" element
     */
    boolean isSetValueDt();
    
    /**
     * Sets the "ValueDt" element
     */
    void setValueDt(java.util.Calendar valueDt);
    
    /**
     * Sets (as xml) the "ValueDt" element
     */
    void xsetValueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType valueDt);
    
    /**
     * Unsets the "ValueDt" element
     */
    void unsetValueDt();
    
    /**
     * Gets the "Memo" element
     */
    java.lang.String getMemo();
    
    /**
     * Gets (as xml) the "Memo" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetMemo();
    
    /**
     * True if has "Memo" element
     */
    boolean isSetMemo();
    
    /**
     * Sets the "Memo" element
     */
    void setMemo(java.lang.String memo);
    
    /**
     * Sets (as xml) the "Memo" element
     */
    void xsetMemo(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type memo);
    
    /**
     * Unsets the "Memo" element
     */
    void unsetMemo();
    
    /**
     * Gets the "ExchRate" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExchangeRateType getExchRate();
    
    /**
     * True if has "ExchRate" element
     */
    boolean isSetExchRate();
    
    /**
     * Sets the "ExchRate" element
     */
    void setExchRate(com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExchangeRateType exchRate);
    
    /**
     * Appends and returns a new empty "ExchRate" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExchangeRateType addNewExchRate();
    
    /**
     * Unsets the "ExchRate" element
     */
    void unsetExchRate();
    
    /**
     * Gets the "BillRefText" element
     */
    java.lang.String getBillRefText();
    
    /**
     * Gets (as xml) the "BillRefText" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetBillRefText();
    
    /**
     * True if has "BillRefText" element
     */
    boolean isSetBillRefText();
    
    /**
     * Sets the "BillRefText" element
     */
    void setBillRefText(java.lang.String billRefText);
    
    /**
     * Sets (as xml) the "BillRefText" element
     */
    void xsetBillRefText(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type billRefText);
    
    /**
     * Unsets the "BillRefText" element
     */
    void unsetBillRefText();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
