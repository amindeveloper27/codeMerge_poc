/*
 * XML Type:  CardSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML CardSelKeysType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface CardSelKeysType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardSelKeysType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cardselkeystypec149type");
    
    /**
     * Gets the "CardPartyIdent" element
     */
    java.lang.String getCardPartyIdent();
    
    /**
     * Gets (as xml) the "CardPartyIdent" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent xgetCardPartyIdent();
    
    /**
     * Sets the "CardPartyIdent" element
     */
    void setCardPartyIdent(java.lang.String cardPartyIdent);
    
    /**
     * Sets (as xml) the "CardPartyIdent" element
     */
    void xsetCardPartyIdent(com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent cardPartyIdent);
    
    /**
     * Gets the "CardIdent" element
     */
    java.lang.String getCardIdent();
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardIdent();
    
    /**
     * True if has "CardIdent" element
     */
    boolean isSetCardIdent();
    
    /**
     * Sets the "CardIdent" element
     */
    void setCardIdent(java.lang.String cardIdent);
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    void xsetCardIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardIdent);
    
    /**
     * Unsets the "CardIdent" element
     */
    void unsetCardIdent();
    
    /**
     * Gets the "CardRef" element
     */
    java.lang.String getCardRef();
    
    /**
     * Gets (as xml) the "CardRef" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardRef();
    
    /**
     * True if has "CardRef" element
     */
    boolean isSetCardRef();
    
    /**
     * Sets the "CardRef" element
     */
    void setCardRef(java.lang.String cardRef);
    
    /**
     * Sets (as xml) the "CardRef" element
     */
    void xsetCardRef(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardRef);
    
    /**
     * Unsets the "CardRef" element
     */
    void unsetCardRef();
    
    /**
     * Gets the "CardType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum getCardType();
    
    /**
     * Gets (as xml) the "CardType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType xgetCardType();
    
    /**
     * Sets the "CardType" element
     */
    void setCardType(com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum cardType);
    
    /**
     * Sets (as xml) the "CardType" element
     */
    void xsetCardType(com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType cardType);
    
    /**
     * Gets the "FromDt" element
     */
    java.util.Calendar getFromDt();
    
    /**
     * Gets (as xml) the "FromDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetFromDt();
    
    /**
     * True if has "FromDt" element
     */
    boolean isSetFromDt();
    
    /**
     * Sets the "FromDt" element
     */
    void setFromDt(java.util.Calendar fromDt);
    
    /**
     * Sets (as xml) the "FromDt" element
     */
    void xsetFromDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType fromDt);
    
    /**
     * Unsets the "FromDt" element
     */
    void unsetFromDt();
    
    /**
     * Gets the "ToDt" element
     */
    java.util.Calendar getToDt();
    
    /**
     * Gets (as xml) the "ToDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetToDt();
    
    /**
     * True if has "ToDt" element
     */
    boolean isSetToDt();
    
    /**
     * Sets the "ToDt" element
     */
    void setToDt(java.util.Calendar toDt);
    
    /**
     * Sets (as xml) the "ToDt" element
     */
    void xsetToDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType toDt);
    
    /**
     * Unsets the "ToDt" element
     */
    void unsetToDt();
    
    /**
     * Gets the "BranchNo" element
     */
    java.lang.String getBranchNo();
    
    /**
     * Gets (as xml) the "BranchNo" element
     */
    org.apache.xmlbeans.XmlString xgetBranchNo();
    
    /**
     * True if has "BranchNo" element
     */
    boolean isSetBranchNo();
    
    /**
     * Sets the "BranchNo" element
     */
    void setBranchNo(java.lang.String branchNo);
    
    /**
     * Sets (as xml) the "BranchNo" element
     */
    void xsetBranchNo(org.apache.xmlbeans.XmlString branchNo);
    
    /**
     * Unsets the "BranchNo" element
     */
    void unsetBranchNo();
    
    /**
     * Gets the "InternationalFlag" element
     */
    boolean getInternationalFlag();
    
    /**
     * Gets (as xml) the "InternationalFlag" element
     */
    org.apache.xmlbeans.XmlBoolean xgetInternationalFlag();
    
    /**
     * True if has "InternationalFlag" element
     */
    boolean isSetInternationalFlag();
    
    /**
     * Sets the "InternationalFlag" element
     */
    void setInternationalFlag(boolean internationalFlag);
    
    /**
     * Sets (as xml) the "InternationalFlag" element
     */
    void xsetInternationalFlag(org.apache.xmlbeans.XmlBoolean internationalFlag);
    
    /**
     * Unsets the "InternationalFlag" element
     */
    void unsetInternationalFlag();
    
    /**
     * An XML CardPartyIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType$CardPartyIdent.
     */
    public interface CardPartyIdent extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardPartyIdent.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cardpartyidentadcfelemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
