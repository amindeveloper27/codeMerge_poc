/*
 * XML Type:  CreditCardPositionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.cards;


/**
 * An XML CreditCardPositionType(@http://www.cibeg.com/esb/financial/objects/v2.0/cards).
 *
 * This is a complex type.
 */
public interface CreditCardPositionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditCardPositionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5D855DED8063E8F6651C7B06086D5EF3").resolveHandle("creditcardpositiontype34eatype");
    
    /**
     * Gets the "CardIdent" element
     */
    java.lang.String getCardIdent();
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetCardIdent();
    
    /**
     * Sets the "CardIdent" element
     */
    void setCardIdent(java.lang.String cardIdent);
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    void xsetCardIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type cardIdent);
    
    /**
     * Gets the "SemaIdent" element
     */
    java.lang.String getSemaIdent();
    
    /**
     * Gets (as xml) the "SemaIdent" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent xgetSemaIdent();
    
    /**
     * True if has "SemaIdent" element
     */
    boolean isSetSemaIdent();
    
    /**
     * Sets the "SemaIdent" element
     */
    void setSemaIdent(java.lang.String semaIdent);
    
    /**
     * Sets (as xml) the "SemaIdent" element
     */
    void xsetSemaIdent(com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent semaIdent);
    
    /**
     * Unsets the "SemaIdent" element
     */
    void unsetSemaIdent();
    
    /**
     * Gets the "CardHolderName" element
     */
    java.lang.String getCardHolderName();
    
    /**
     * Gets (as xml) the "CardHolderName" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type xgetCardHolderName();
    
    /**
     * True if has "CardHolderName" element
     */
    boolean isSetCardHolderName();
    
    /**
     * Sets the "CardHolderName" element
     */
    void setCardHolderName(java.lang.String cardHolderName);
    
    /**
     * Sets (as xml) the "CardHolderName" element
     */
    void xsetCardHolderName(com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type cardHolderName);
    
    /**
     * Unsets the "CardHolderName" element
     */
    void unsetCardHolderName();
    
    /**
     * Gets the "ExpDt" element
     */
    java.lang.String getExpDt();
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType xgetExpDt();
    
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
    void xsetExpDt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType expDt);
    
    /**
     * Unsets the "ExpDt" element
     */
    void unsetExpDt();
    
    /**
     * Gets the "CardSatus" element
     */
    java.lang.String getCardSatus();
    
    /**
     * Gets (as xml) the "CardSatus" element
     */
    org.apache.xmlbeans.XmlString xgetCardSatus();
    
    /**
     * True if has "CardSatus" element
     */
    boolean isSetCardSatus();
    
    /**
     * Sets the "CardSatus" element
     */
    void setCardSatus(java.lang.String cardSatus);
    
    /**
     * Sets (as xml) the "CardSatus" element
     */
    void xsetCardSatus(org.apache.xmlbeans.XmlString cardSatus);
    
    /**
     * Unsets the "CardSatus" element
     */
    void unsetCardSatus();
    
    /**
     * Gets the "TotalLimit" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getTotalLimit();
    
    /**
     * True if has "TotalLimit" element
     */
    boolean isSetTotalLimit();
    
    /**
     * Sets the "TotalLimit" element
     */
    void setTotalLimit(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType totalLimit);
    
    /**
     * Appends and returns a new empty "TotalLimit" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewTotalLimit();
    
    /**
     * Unsets the "TotalLimit" element
     */
    void unsetTotalLimit();
    
    /**
     * An XML SemaIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType$SemaIdent.
     */
    public interface SemaIdent extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SemaIdent.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5D855DED8063E8F6651C7B06086D5EF3").resolveHandle("semaident87a4elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent newInstance() {
              return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
