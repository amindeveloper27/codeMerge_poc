/*
 * XML Type:  CardActivityInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards;


/**
 * An XML CardActivityInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public interface CardActivityInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardActivityInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("cardactivityinfotype0109type");
    
    /**
     * Gets the "ActivityUserIdent" element
     */
    java.lang.String getActivityUserIdent();
    
    /**
     * Gets (as xml) the "ActivityUserIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type xgetActivityUserIdent();
    
    /**
     * True if has "ActivityUserIdent" element
     */
    boolean isSetActivityUserIdent();
    
    /**
     * Sets the "ActivityUserIdent" element
     */
    void setActivityUserIdent(java.lang.String activityUserIdent);
    
    /**
     * Sets (as xml) the "ActivityUserIdent" element
     */
    void xsetActivityUserIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type activityUserIdent);
    
    /**
     * Unsets the "ActivityUserIdent" element
     */
    void unsetActivityUserIdent();
    
    /**
     * Gets the "ActivityType" element
     */
    java.lang.String getActivityType();
    
    /**
     * Gets (as xml) the "ActivityType" element
     */
    org.apache.xmlbeans.XmlString xgetActivityType();
    
    /**
     * True if has "ActivityType" element
     */
    boolean isSetActivityType();
    
    /**
     * Sets the "ActivityType" element
     */
    void setActivityType(java.lang.String activityType);
    
    /**
     * Sets (as xml) the "ActivityType" element
     */
    void xsetActivityType(org.apache.xmlbeans.XmlString activityType);
    
    /**
     * Unsets the "ActivityType" element
     */
    void unsetActivityType();
    
    /**
     * Gets the "ActivityDesc" element
     */
    java.lang.String getActivityDesc();
    
    /**
     * Gets (as xml) the "ActivityDesc" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetActivityDesc();
    
    /**
     * True if has "ActivityDesc" element
     */
    boolean isSetActivityDesc();
    
    /**
     * Sets the "ActivityDesc" element
     */
    void setActivityDesc(java.lang.String activityDesc);
    
    /**
     * Sets (as xml) the "ActivityDesc" element
     */
    void xsetActivityDesc(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type activityDesc);
    
    /**
     * Unsets the "ActivityDesc" element
     */
    void unsetActivityDesc();
    
    /**
     * Gets the "ActivityDt" element
     */
    java.util.Calendar getActivityDt();
    
    /**
     * Gets (as xml) the "ActivityDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType xgetActivityDt();
    
    /**
     * True if has "ActivityDt" element
     */
    boolean isSetActivityDt();
    
    /**
     * Sets the "ActivityDt" element
     */
    void setActivityDt(java.util.Calendar activityDt);
    
    /**
     * Sets (as xml) the "ActivityDt" element
     */
    void xsetActivityDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType activityDt);
    
    /**
     * Unsets the "ActivityDt" element
     */
    void unsetActivityDt();
    
    /**
     * Gets the "ActivityTm" element
     */
    java.util.Calendar getActivityTm();
    
    /**
     * Gets (as xml) the "ActivityTm" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.TimeType xgetActivityTm();
    
    /**
     * True if has "ActivityTm" element
     */
    boolean isSetActivityTm();
    
    /**
     * Sets the "ActivityTm" element
     */
    void setActivityTm(java.util.Calendar activityTm);
    
    /**
     * Sets (as xml) the "ActivityTm" element
     */
    void xsetActivityTm(com.cibeg.www.esb.common.v6_0.simpletypes.TimeType activityTm);
    
    /**
     * Unsets the "ActivityTm" element
     */
    void unsetActivityTm();
    
    /**
     * Gets the "ActivityReason" element
     */
    java.lang.String getActivityReason();
    
    /**
     * Gets (as xml) the "ActivityReason" element
     */
    org.apache.xmlbeans.XmlString xgetActivityReason();
    
    /**
     * True if has "ActivityReason" element
     */
    boolean isSetActivityReason();
    
    /**
     * Sets the "ActivityReason" element
     */
    void setActivityReason(java.lang.String activityReason);
    
    /**
     * Sets (as xml) the "ActivityReason" element
     */
    void xsetActivityReason(org.apache.xmlbeans.XmlString activityReason);
    
    /**
     * Unsets the "ActivityReason" element
     */
    void unsetActivityReason();
    
    /**
     * Gets the "ActivitySuperUserIdent" element
     */
    java.lang.String getActivitySuperUserIdent();
    
    /**
     * Gets (as xml) the "ActivitySuperUserIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type xgetActivitySuperUserIdent();
    
    /**
     * True if has "ActivitySuperUserIdent" element
     */
    boolean isSetActivitySuperUserIdent();
    
    /**
     * Sets the "ActivitySuperUserIdent" element
     */
    void setActivitySuperUserIdent(java.lang.String activitySuperUserIdent);
    
    /**
     * Sets (as xml) the "ActivitySuperUserIdent" element
     */
    void xsetActivitySuperUserIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type activitySuperUserIdent);
    
    /**
     * Unsets the "ActivitySuperUserIdent" element
     */
    void unsetActivitySuperUserIdent();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
