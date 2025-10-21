/*
 * XML Type:  CardStatusModAddRqType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.cards;


/**
 * An XML CardStatusModAddRqType(@http://www.cibeg.com/esb/financial/objects/v5.0/cards).
 *
 * This is a complex type.
 */
public interface CardStatusModAddRqType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardStatusModAddRqType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sBB749DA495C1D2486B97D9BB0E8EAAE9").resolveHandle("cardstatusmodaddrqtypeb89btype");
    
    /**
     * Gets the "StopReasonCode" element
     */
    java.lang.String getStopReasonCode();
    
    /**
     * Gets (as xml) the "StopReasonCode" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC2Type xgetStopReasonCode();
    
    /**
     * Sets the "StopReasonCode" element
     */
    void setStopReasonCode(java.lang.String stopReasonCode);
    
    /**
     * Sets (as xml) the "StopReasonCode" element
     */
    void xsetStopReasonCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC2Type stopReasonCode);
    
    /**
     * Gets the "ActionCode" element
     */
    java.lang.String getActionCode();
    
    /**
     * Gets (as xml) the "ActionCode" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC2Type xgetActionCode();
    
    /**
     * Sets the "ActionCode" element
     */
    void setActionCode(java.lang.String actionCode);
    
    /**
     * Sets (as xml) the "ActionCode" element
     */
    void xsetActionCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC2Type actionCode);
    
    /**
     * Gets the "RegionCode" element
     */
    java.lang.String getRegionCode();
    
    /**
     * Gets (as xml) the "RegionCode" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC6Type xgetRegionCode();
    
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
    void xsetRegionCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC6Type regionCode);
    
    /**
     * Unsets the "RegionCode" element
     */
    void unsetRegionCode();
    
    /**
     * Gets the "ReissueInd" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.cards.ActivationIndType.Enum getReissueInd();
    
    /**
     * Gets (as xml) the "ReissueInd" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.cards.ActivationIndType xgetReissueInd();
    
    /**
     * Sets the "ReissueInd" element
     */
    void setReissueInd(com.cibeg.www.esb.financial.objects.v5_0.cards.ActivationIndType.Enum reissueInd);
    
    /**
     * Sets (as xml) the "ReissueInd" element
     */
    void xsetReissueInd(com.cibeg.www.esb.financial.objects.v5_0.cards.ActivationIndType reissueInd);
    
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
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardStatusModAddRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
