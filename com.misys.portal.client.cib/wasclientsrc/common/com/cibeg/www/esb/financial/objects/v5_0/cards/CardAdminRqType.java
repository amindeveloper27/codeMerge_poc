/*
 * XML Type:  CardAdminRqType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.cards;


/**
 * An XML CardAdminRqType(@http://www.cibeg.com/esb/financial/objects/v5.0/cards).
 *
 * This is a complex type.
 */
public interface CardAdminRqType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardAdminRqType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sBB749DA495C1D2486B97D9BB0E8EAAE9").resolveHandle("cardadminrqtype17c7type");
    
    /**
     * Gets the "CardselKey" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.cards.CardSelKeysType getCardselKey();
    
    /**
     * Sets the "CardselKey" element
     */
    void setCardselKey(com.cibeg.www.esb.financial.objects.v5_0.cards.CardSelKeysType cardselKey);
    
    /**
     * Appends and returns a new empty "CardselKey" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.cards.CardSelKeysType addNewCardselKey();
    
    /**
     * Gets the "ExpDt" element
     */
    java.lang.String getExpDt();
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.ExpiryDateType xgetExpDt();
    
    /**
     * True if has "ExpDt" element
     */
    boolean isSetExpDt();
    
    /**
     * Sets the "ExpDt" element
     */
    void setExpDt(java.lang.String expDt);
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    void xsetExpDt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.ExpiryDateType expDt);
    
    /**
     * Unsets the "ExpDt" element
     */
    void unsetExpDt();
    
    /**
     * Gets the "PIN" element
     */
    java.lang.String getPIN();
    
    /**
     * Gets (as xml) the "PIN" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetPIN();
    
    /**
     * True if has "PIN" element
     */
    boolean isSetPIN();
    
    /**
     * Sets the "PIN" element
     */
    void setPIN(java.lang.String pin);
    
    /**
     * Sets (as xml) the "PIN" element
     */
    void xsetPIN(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type pin);
    
    /**
     * Unsets the "PIN" element
     */
    void unsetPIN();
    
    /**
     * Gets the "ActionType" element
     */
    java.lang.String getActionType();
    
    /**
     * Gets (as xml) the "ActionType" element
     */
    com.cibeg.www.esb.common.v5_0.enums.CardAdminstrationActionTypeEnumType xgetActionType();
    
    /**
     * True if has "ActionType" element
     */
    boolean isSetActionType();
    
    /**
     * Sets the "ActionType" element
     */
    void setActionType(java.lang.String actionType);
    
    /**
     * Sets (as xml) the "ActionType" element
     */
    void xsetActionType(com.cibeg.www.esb.common.v5_0.enums.CardAdminstrationActionTypeEnumType actionType);
    
    /**
     * Unsets the "ActionType" element
     */
    void unsetActionType();
    
    /**
     * Gets the "CorrespondenceInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType getCorrespondenceInfo();
    
    /**
     * True if has "CorrespondenceInfo" element
     */
    boolean isSetCorrespondenceInfo();
    
    /**
     * Sets the "CorrespondenceInfo" element
     */
    void setCorrespondenceInfo(com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType correspondenceInfo);
    
    /**
     * Appends and returns a new empty "CorrespondenceInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType addNewCorrespondenceInfo();
    
    /**
     * Unsets the "CorrespondenceInfo" element
     */
    void unsetCorrespondenceInfo();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardAdminRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
