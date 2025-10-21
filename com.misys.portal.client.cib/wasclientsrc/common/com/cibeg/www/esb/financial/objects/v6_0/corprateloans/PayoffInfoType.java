/*
 * XML Type:  PayoffInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.corprateloans;


/**
 * An XML PayoffInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans).
 *
 * This is a complex type.
 */
public interface PayoffInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PayoffInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("payoffinfotypeba27type");
    
    /**
     * Gets the "FromAcctRef" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType getFromAcctRef();
    
    /**
     * Sets the "FromAcctRef" element
     */
    void setFromAcctRef(com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType fromAcctRef);
    
    /**
     * Appends and returns a new empty "FromAcctRef" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType addNewFromAcctRef();
    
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
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetDueDt();
    
    /**
     * Sets the "DueDt" element
     */
    void setDueDt(java.util.Calendar dueDt);
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    void xsetDueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType dueDt);
    
    /**
     * Gets the "PartialPayoffInd" element
     */
    boolean getPartialPayoffInd();
    
    /**
     * Gets (as xml) the "PartialPayoffInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetPartialPayoffInd();
    
    /**
     * True if has "PartialPayoffInd" element
     */
    boolean isSetPartialPayoffInd();
    
    /**
     * Sets the "PartialPayoffInd" element
     */
    void setPartialPayoffInd(boolean partialPayoffInd);
    
    /**
     * Sets (as xml) the "PartialPayoffInd" element
     */
    void xsetPartialPayoffInd(org.apache.xmlbeans.XmlBoolean partialPayoffInd);
    
    /**
     * Unsets the "PartialPayoffInd" element
     */
    void unsetPartialPayoffInd();
    
    /**
     * Gets the "ScheduleInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType getScheduleInfo();
    
    /**
     * True if has "ScheduleInfo" element
     */
    boolean isSetScheduleInfo();
    
    /**
     * Sets the "ScheduleInfo" element
     */
    void setScheduleInfo(com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType scheduleInfo);
    
    /**
     * Appends and returns a new empty "ScheduleInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType addNewScheduleInfo();
    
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
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
