/*
 * XML Type:  TransactionLimitEXT
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes;


/**
 * An XML TransactionLimitEXT(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public interface TransactionLimitEXT extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionLimitEXT.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("transactionlimitext33dftype");
    
    /**
     * Gets the "TrnType" element
     */
    java.lang.String getTrnType();
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType xgetTrnType();
    
    /**
     * True if has "TrnType" element
     */
    boolean isSetTrnType();
    
    /**
     * Sets the "TrnType" element
     */
    void setTrnType(java.lang.String trnType);
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    void xsetTrnType(com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType trnType);
    
    /**
     * Unsets the "TrnType" element
     */
    void unsetTrnType();
    
    /**
     * Gets the "TrnSubType" element
     */
    java.lang.String getTrnSubType();
    
    /**
     * Gets (as xml) the "TrnSubType" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetTrnSubType();
    
    /**
     * True if has "TrnSubType" element
     */
    boolean isSetTrnSubType();
    
    /**
     * Sets the "TrnSubType" element
     */
    void setTrnSubType(java.lang.String trnSubType);
    
    /**
     * Sets (as xml) the "TrnSubType" element
     */
    void xsetTrnSubType(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type trnSubType);
    
    /**
     * Unsets the "TrnSubType" element
     */
    void unsetTrnSubType();
    
    /**
     * Gets the "TrnSrc" element
     */
    java.lang.String getTrnSrc();
    
    /**
     * Gets (as xml) the "TrnSrc" element
     */
    com.cibeg.www.esb.common.v6_0.enums.TransactionSourceOpenEnumType xgetTrnSrc();
    
    /**
     * True if has "TrnSrc" element
     */
    boolean isSetTrnSrc();
    
    /**
     * Sets the "TrnSrc" element
     */
    void setTrnSrc(java.lang.String trnSrc);
    
    /**
     * Sets (as xml) the "TrnSrc" element
     */
    void xsetTrnSrc(com.cibeg.www.esb.common.v6_0.enums.TransactionSourceOpenEnumType trnSrc);
    
    /**
     * Unsets the "TrnSrc" element
     */
    void unsetTrnSrc();
    
    /**
     * Gets the "LimitType" element
     */
    java.lang.String getLimitType();
    
    /**
     * Gets (as xml) the "LimitType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.LimitTypeOpenEnumType xgetLimitType();
    
    /**
     * True if has "LimitType" element
     */
    boolean isSetLimitType();
    
    /**
     * Sets the "LimitType" element
     */
    void setLimitType(java.lang.String limitType);
    
    /**
     * Sets (as xml) the "LimitType" element
     */
    void xsetLimitType(com.cibeg.www.esb.common.v6_0.enums.LimitTypeOpenEnumType limitType);
    
    /**
     * Unsets the "LimitType" element
     */
    void unsetLimitType();
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmt();
    
    /**
     * True if has "CurAmt" element
     */
    boolean isSetCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Unsets the "CurAmt" element
     */
    void unsetCurAmt();
    
    /**
     * Gets the "LimitCount" element
     */
    long getLimitCount();
    
    /**
     * Gets (as xml) the "LimitCount" element
     */
    org.apache.xmlbeans.XmlLong xgetLimitCount();
    
    /**
     * True if has "LimitCount" element
     */
    boolean isSetLimitCount();
    
    /**
     * Sets the "LimitCount" element
     */
    void setLimitCount(long limitCount);
    
    /**
     * Sets (as xml) the "LimitCount" element
     */
    void xsetLimitCount(org.apache.xmlbeans.XmlLong limitCount);
    
    /**
     * Unsets the "LimitCount" element
     */
    void unsetLimitCount();
    
    /**
     * Gets the "LimitMemo" element
     */
    java.lang.String getLimitMemo();
    
    /**
     * Gets (as xml) the "LimitMemo" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetLimitMemo();
    
    /**
     * True if has "LimitMemo" element
     */
    boolean isSetLimitMemo();
    
    /**
     * Sets the "LimitMemo" element
     */
    void setLimitMemo(java.lang.String limitMemo);
    
    /**
     * Sets (as xml) the "LimitMemo" element
     */
    void xsetLimitMemo(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type limitMemo);
    
    /**
     * Unsets the "LimitMemo" element
     */
    void unsetLimitMemo();
    
    /**
     * Gets the "LimitMemolist" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.LimitMemoListType getLimitMemolist();
    
    /**
     * True if has "LimitMemolist" element
     */
    boolean isSetLimitMemolist();
    
    /**
     * Sets the "LimitMemolist" element
     */
    void setLimitMemolist(com.cibeg.www.esb.financial.objects.v6_0.commontypes.LimitMemoListType limitMemolist);
    
    /**
     * Appends and returns a new empty "LimitMemolist" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.LimitMemoListType addNewLimitMemolist();
    
    /**
     * Unsets the "LimitMemolist" element
     */
    void unsetLimitMemolist();
    
    /**
     * Gets the "ExpDt" element
     */
    java.util.Calendar getExpDt();
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetExpDt();
    
    /**
     * True if has "ExpDt" element
     */
    boolean isSetExpDt();
    
    /**
     * Sets the "ExpDt" element
     */
    void setExpDt(java.util.Calendar expDt);
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    void xsetExpDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType expDt);
    
    /**
     * Unsets the "ExpDt" element
     */
    void unsetExpDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimitEXT) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
