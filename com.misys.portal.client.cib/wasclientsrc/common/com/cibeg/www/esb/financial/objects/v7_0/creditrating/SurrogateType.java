/*
 * XML Type:  SurrogateType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating;


/**
 * An XML SurrogateType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public interface SurrogateType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SurrogateType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("surrogatetype1c16type");
    
    /**
     * Gets the "Gender" element
     */
    com.cibeg.www.esb.common.v7_0.enums.GenderEnumType.Enum getGender();
    
    /**
     * Gets (as xml) the "Gender" element
     */
    com.cibeg.www.esb.common.v7_0.enums.GenderEnumType xgetGender();
    
    /**
     * Sets the "Gender" element
     */
    void setGender(com.cibeg.www.esb.common.v7_0.enums.GenderEnumType.Enum gender);
    
    /**
     * Sets (as xml) the "Gender" element
     */
    void xsetGender(com.cibeg.www.esb.common.v7_0.enums.GenderEnumType gender);
    
    /**
     * Gets the "BirthDt" element
     */
    java.util.Calendar getBirthDt();
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetBirthDt();
    
    /**
     * Sets the "BirthDt" element
     */
    void setBirthDt(java.util.Calendar birthDt);
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    void xsetBirthDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType birthDt);
    
    /**
     * Gets the "SurGenderIdent" element
     */
    java.lang.String getSurGenderIdent();
    
    /**
     * Gets (as xml) the "SurGenderIdent" element
     */
    org.apache.xmlbeans.XmlString xgetSurGenderIdent();
    
    /**
     * True if has "SurGenderIdent" element
     */
    boolean isSetSurGenderIdent();
    
    /**
     * Sets the "SurGenderIdent" element
     */
    void setSurGenderIdent(java.lang.String surGenderIdent);
    
    /**
     * Sets (as xml) the "SurGenderIdent" element
     */
    void xsetSurGenderIdent(org.apache.xmlbeans.XmlString surGenderIdent);
    
    /**
     * Unsets the "SurGenderIdent" element
     */
    void unsetSurGenderIdent();
    
    /**
     * Gets the "SurGenderValue" element
     */
    java.lang.String getSurGenderValue();
    
    /**
     * Gets (as xml) the "SurGenderValue" element
     */
    org.apache.xmlbeans.XmlString xgetSurGenderValue();
    
    /**
     * True if has "SurGenderValue" element
     */
    boolean isSetSurGenderValue();
    
    /**
     * Sets the "SurGenderValue" element
     */
    void setSurGenderValue(java.lang.String surGenderValue);
    
    /**
     * Sets (as xml) the "SurGenderValue" element
     */
    void xsetSurGenderValue(org.apache.xmlbeans.XmlString surGenderValue);
    
    /**
     * Unsets the "SurGenderValue" element
     */
    void unsetSurGenderValue();
    
    /**
     * Gets the "SurBirthDtIdent" element
     */
    java.lang.String getSurBirthDtIdent();
    
    /**
     * Gets (as xml) the "SurBirthDtIdent" element
     */
    org.apache.xmlbeans.XmlString xgetSurBirthDtIdent();
    
    /**
     * True if has "SurBirthDtIdent" element
     */
    boolean isSetSurBirthDtIdent();
    
    /**
     * Sets the "SurBirthDtIdent" element
     */
    void setSurBirthDtIdent(java.lang.String surBirthDtIdent);
    
    /**
     * Sets (as xml) the "SurBirthDtIdent" element
     */
    void xsetSurBirthDtIdent(org.apache.xmlbeans.XmlString surBirthDtIdent);
    
    /**
     * Unsets the "SurBirthDtIdent" element
     */
    void unsetSurBirthDtIdent();
    
    /**
     * Gets the "SurBirthDtValue" element
     */
    java.lang.String getSurBirthDtValue();
    
    /**
     * Gets (as xml) the "SurBirthDtValue" element
     */
    org.apache.xmlbeans.XmlString xgetSurBirthDtValue();
    
    /**
     * True if has "SurBirthDtValue" element
     */
    boolean isSetSurBirthDtValue();
    
    /**
     * Sets the "SurBirthDtValue" element
     */
    void setSurBirthDtValue(java.lang.String surBirthDtValue);
    
    /**
     * Sets (as xml) the "SurBirthDtValue" element
     */
    void xsetSurBirthDtValue(org.apache.xmlbeans.XmlString surBirthDtValue);
    
    /**
     * Unsets the "SurBirthDtValue" element
     */
    void unsetSurBirthDtValue();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SurrogateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
