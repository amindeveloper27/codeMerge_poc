/*
 * XML Type:  PropertyAppraisalInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans;


/**
 * An XML PropertyAppraisalInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public interface PropertyAppraisalInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PropertyAppraisalInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("propertyappraisalinfotypefe0ctype");
    
    /**
     * Gets the "Value" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getValue();
    
    /**
     * True if has "Value" element
     */
    boolean isSetValue();
    
    /**
     * Sets the "Value" element
     */
    void setValue(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType value);
    
    /**
     * Appends and returns a new empty "Value" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewValue();
    
    /**
     * Unsets the "Value" element
     */
    void unsetValue();
    
    /**
     * Gets the "ForiegnValue" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getForiegnValue();
    
    /**
     * True if has "ForiegnValue" element
     */
    boolean isSetForiegnValue();
    
    /**
     * Sets the "ForiegnValue" element
     */
    void setForiegnValue(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType foriegnValue);
    
    /**
     * Appends and returns a new empty "ForiegnValue" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewForiegnValue();
    
    /**
     * Unsets the "ForiegnValue" element
     */
    void unsetForiegnValue();
    
    /**
     * Gets the "ListedName" element
     */
    java.lang.String getListedName();
    
    /**
     * Gets (as xml) the "ListedName" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetListedName();
    
    /**
     * True if has "ListedName" element
     */
    boolean isSetListedName();
    
    /**
     * Sets the "ListedName" element
     */
    void setListedName(java.lang.String listedName);
    
    /**
     * Sets (as xml) the "ListedName" element
     */
    void xsetListedName(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type listedName);
    
    /**
     * Unsets the "ListedName" element
     */
    void unsetListedName();
    
    /**
     * Gets the "ListedNumber" element
     */
    java.lang.String getListedNumber();
    
    /**
     * Gets (as xml) the "ListedNumber" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetListedNumber();
    
    /**
     * True if has "ListedNumber" element
     */
    boolean isSetListedNumber();
    
    /**
     * Sets the "ListedNumber" element
     */
    void setListedNumber(java.lang.String listedNumber);
    
    /**
     * Sets (as xml) the "ListedNumber" element
     */
    void xsetListedNumber(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type listedNumber);
    
    /**
     * Unsets the "ListedNumber" element
     */
    void unsetListedNumber();
    
    /**
     * Gets the "ApprDt" element
     */
    java.util.Calendar getApprDt();
    
    /**
     * Gets (as xml) the "ApprDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetApprDt();
    
    /**
     * True if has "ApprDt" element
     */
    boolean isSetApprDt();
    
    /**
     * Sets the "ApprDt" element
     */
    void setApprDt(java.util.Calendar apprDt);
    
    /**
     * Sets (as xml) the "ApprDt" element
     */
    void xsetApprDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType apprDt);
    
    /**
     * Unsets the "ApprDt" element
     */
    void unsetApprDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
