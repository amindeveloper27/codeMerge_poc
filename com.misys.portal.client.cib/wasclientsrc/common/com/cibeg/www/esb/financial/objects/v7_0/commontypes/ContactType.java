/*
 * XML Type:  ContactType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes;


/**
 * An XML ContactType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public interface ContactType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ContactType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("contacttype6a36type");
    
    /**
     * Gets the "Locator" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.LocatorType getLocator();
    
    /**
     * True if has "Locator" element
     */
    boolean isSetLocator();
    
    /**
     * Sets the "Locator" element
     */
    void setLocator(com.cibeg.www.esb.financial.objects.v7_0.commontypes.LocatorType locator);
    
    /**
     * Appends and returns a new empty "Locator" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.LocatorType addNewLocator();
    
    /**
     * Unsets the "Locator" element
     */
    void unsetLocator();
    
    /**
     * Gets the "ContactType" element
     */
    java.lang.String getContactType();
    
    /**
     * Gets (as xml) the "ContactType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.ContactTypeOpenEnumType xgetContactType();
    
    /**
     * True if has "ContactType" element
     */
    boolean isSetContactType();
    
    /**
     * Sets the "ContactType" element
     */
    void setContactType(java.lang.String contactType);
    
    /**
     * Sets (as xml) the "ContactType" element
     */
    void xsetContactType(com.cibeg.www.esb.common.v7_0.enums.ContactTypeOpenEnumType contactType);
    
    /**
     * Unsets the "ContactType" element
     */
    void unsetContactType();
    
    /**
     * Gets the "PreferredInd" element
     */
    boolean getPreferredInd();
    
    /**
     * Gets (as xml) the "PreferredInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetPreferredInd();
    
    /**
     * True if has "PreferredInd" element
     */
    boolean isSetPreferredInd();
    
    /**
     * Sets the "PreferredInd" element
     */
    void setPreferredInd(boolean preferredInd);
    
    /**
     * Sets (as xml) the "PreferredInd" element
     */
    void xsetPreferredInd(org.apache.xmlbeans.XmlBoolean preferredInd);
    
    /**
     * Unsets the "PreferredInd" element
     */
    void unsetPreferredInd();
    
    /**
     * Gets the "ContactName" element
     */
    java.lang.String getContactName();
    
    /**
     * Gets (as xml) the "ContactName" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C40Type xgetContactName();
    
    /**
     * True if has "ContactName" element
     */
    boolean isSetContactName();
    
    /**
     * Sets the "ContactName" element
     */
    void setContactName(java.lang.String contactName);
    
    /**
     * Sets (as xml) the "ContactName" element
     */
    void xsetContactName(com.cibeg.www.esb.common.v7_0.simpletypes.C40Type contactName);
    
    /**
     * Unsets the "ContactName" element
     */
    void unsetContactName();
    
    /**
     * Gets the "TimeFrame" element
     */
    java.util.Calendar getTimeFrame();
    
    /**
     * Gets (as xml) the "TimeFrame" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType xgetTimeFrame();
    
    /**
     * True if has "TimeFrame" element
     */
    boolean isSetTimeFrame();
    
    /**
     * Sets the "TimeFrame" element
     */
    void setTimeFrame(java.util.Calendar timeFrame);
    
    /**
     * Sets (as xml) the "TimeFrame" element
     */
    void xsetTimeFrame(com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType timeFrame);
    
    /**
     * Unsets the "TimeFrame" element
     */
    void unsetTimeFrame();
    
    /**
     * Gets the "JobTitle" element
     */
    java.lang.String getJobTitle();
    
    /**
     * Gets (as xml) the "JobTitle" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C32Type xgetJobTitle();
    
    /**
     * True if has "JobTitle" element
     */
    boolean isSetJobTitle();
    
    /**
     * Sets the "JobTitle" element
     */
    void setJobTitle(java.lang.String jobTitle);
    
    /**
     * Sets (as xml) the "JobTitle" element
     */
    void xsetJobTitle(com.cibeg.www.esb.common.v7_0.simpletypes.C32Type jobTitle);
    
    /**
     * Unsets the "JobTitle" element
     */
    void unsetJobTitle();
    
    /**
     * Gets the "DoNotSolicitInd" element
     */
    boolean getDoNotSolicitInd();
    
    /**
     * Gets (as xml) the "DoNotSolicitInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetDoNotSolicitInd();
    
    /**
     * True if has "DoNotSolicitInd" element
     */
    boolean isSetDoNotSolicitInd();
    
    /**
     * Sets the "DoNotSolicitInd" element
     */
    void setDoNotSolicitInd(boolean doNotSolicitInd);
    
    /**
     * Sets (as xml) the "DoNotSolicitInd" element
     */
    void xsetDoNotSolicitInd(org.apache.xmlbeans.XmlBoolean doNotSolicitInd);
    
    /**
     * Unsets the "DoNotSolicitInd" element
     */
    void unsetDoNotSolicitInd();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ContactType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
