/*
 * XML Type:  CardStatusModAddRqType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards;


/**
 * An XML CardStatusModAddRqType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public interface CardStatusModAddRqType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardStatusModAddRqType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("cardstatusmodaddrqtype279ctype");
    
    /**
     * Gets the "StopCode" element
     */
    java.lang.String getStopCode();
    
    /**
     * Gets (as xml) the "StopCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type xgetStopCode();
    
    /**
     * True if has "StopCode" element
     */
    boolean isSetStopCode();
    
    /**
     * Sets the "StopCode" element
     */
    void setStopCode(java.lang.String stopCode);
    
    /**
     * Sets (as xml) the "StopCode" element
     */
    void xsetStopCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type stopCode);
    
    /**
     * Unsets the "StopCode" element
     */
    void unsetStopCode();
    
    /**
     * Gets the "StopReason" element
     */
    java.lang.String getStopReason();
    
    /**
     * Gets (as xml) the "StopReason" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type xgetStopReason();
    
    /**
     * True if has "StopReason" element
     */
    boolean isSetStopReason();
    
    /**
     * Sets the "StopReason" element
     */
    void setStopReason(java.lang.String stopReason);
    
    /**
     * Sets (as xml) the "StopReason" element
     */
    void xsetStopReason(com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type stopReason);
    
    /**
     * Unsets the "StopReason" element
     */
    void unsetStopReason();
    
    /**
     * Gets the "ActionCode" element
     */
    java.lang.String getActionCode();
    
    /**
     * Gets (as xml) the "ActionCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type xgetActionCode();
    
    /**
     * Sets the "ActionCode" element
     */
    void setActionCode(java.lang.String actionCode);
    
    /**
     * Sets (as xml) the "ActionCode" element
     */
    void xsetActionCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type actionCode);
    
    /**
     * Gets the "RegionCode" element
     */
    java.lang.String getRegionCode();
    
    /**
     * Gets (as xml) the "RegionCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetRegionCode();
    
    /**
     * True if has "RegionCode" element
     */
    boolean isSetRegionCode();
    
    /**
     * Sets the "RegionCode" element
     */
    void setRegionCode(java.lang.String regionCode);
    
    /**
     * Sets (as xml) the "RegionCode" element
     */
    void xsetRegionCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type regionCode);
    
    /**
     * Unsets the "RegionCode" element
     */
    void unsetRegionCode();
    
    /**
     * Gets the "ReissueInd" element
     */
    java.lang.String getReissueInd();
    
    /**
     * Gets (as xml) the "ReissueInd" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type xgetReissueInd();
    
    /**
     * Sets the "ReissueInd" element
     */
    void setReissueInd(java.lang.String reissueInd);
    
    /**
     * Sets (as xml) the "ReissueInd" element
     */
    void xsetReissueInd(com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type reissueInd);
    
    /**
     * Gets the "ActivationInd" element
     */
    boolean getActivationInd();
    
    /**
     * Gets (as xml) the "ActivationInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetActivationInd();
    
    /**
     * Sets the "ActivationInd" element
     */
    void setActivationInd(boolean activationInd);
    
    /**
     * Sets (as xml) the "ActivationInd" element
     */
    void xsetActivationInd(org.apache.xmlbeans.XmlBoolean activationInd);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
