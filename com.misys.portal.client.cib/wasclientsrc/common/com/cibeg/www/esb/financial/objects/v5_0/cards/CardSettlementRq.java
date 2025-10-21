/*
 * XML Type:  CardSettlementRq
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.cards;


/**
 * An XML CardSettlementRq(@http://www.cibeg.com/esb/financial/objects/v5.0/cards).
 *
 * This is a complex type.
 */
public interface CardSettlementRq extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardSettlementRq.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sBB749DA495C1D2486B97D9BB0E8EAAE9").resolveHandle("cardsettlementrq13d9type");
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetPartyIdent();
    
    /**
     * True if has "PartyIdent" element
     */
    boolean isSetPartyIdent();
    
    /**
     * Sets the "PartyIdent" element
     */
    void setPartyIdent(java.lang.String partyIdent);
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    void xsetPartyIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "CardPartyIdent" element
     */
    java.lang.String getCardPartyIdent();
    
    /**
     * Gets (as xml) the "CardPartyIdent" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq.CardPartyIdent xgetCardPartyIdent();
    
    /**
     * Sets the "CardPartyIdent" element
     */
    void setCardPartyIdent(java.lang.String cardPartyIdent);
    
    /**
     * Sets (as xml) the "CardPartyIdent" element
     */
    void xsetCardPartyIdent(com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq.CardPartyIdent cardPartyIdent);
    
    /**
     * Gets the "CardIdent" element
     */
    java.lang.String getCardIdent();
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetCardIdent();
    
    /**
     * Sets the "CardIdent" element
     */
    void setCardIdent(java.lang.String cardIdent);
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    void xsetCardIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type cardIdent);
    
    /**
     * Gets the "CardBrand" element
     */
    java.lang.String getCardBrand();
    
    /**
     * Gets (as xml) the "CardBrand" element
     */
    com.cibeg.www.esb.common.v5_0.enums.CardBrandOpenEnumType xgetCardBrand();
    
    /**
     * Sets the "CardBrand" element
     */
    void setCardBrand(java.lang.String cardBrand);
    
    /**
     * Sets (as xml) the "CardBrand" element
     */
    void xsetCardBrand(com.cibeg.www.esb.common.v5_0.enums.CardBrandOpenEnumType cardBrand);
    
    /**
     * Gets the "CardHolderName" element
     */
    java.lang.String getCardHolderName();
    
    /**
     * Gets (as xml) the "CardHolderName" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C80Type xgetCardHolderName();
    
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
    void xsetCardHolderName(com.cibeg.www.esb.common.v5_0.simpletypes.C80Type cardHolderName);
    
    /**
     * Unsets the "CardHolderName" element
     */
    void unsetCardHolderName();
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType xgetAcctNum();
    
    /**
     * Sets the "AcctNum" element
     */
    void setAcctNum(java.lang.String acctNum);
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    void xsetAcctNum(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType acctNum);
    
    /**
     * Gets the "SettlementAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getSettlementAmt();
    
    /**
     * Sets the "SettlementAmt" element
     */
    void setSettlementAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType settlementAmt);
    
    /**
     * Appends and returns a new empty "SettlementAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewSettlementAmt();
    
    /**
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetDueDt();
    
    /**
     * True if has "DueDt" element
     */
    boolean isSetDueDt();
    
    /**
     * Sets the "DueDt" element
     */
    void setDueDt(java.util.Calendar dueDt);
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    void xsetDueDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType dueDt);
    
    /**
     * Unsets the "DueDt" element
     */
    void unsetDueDt();
    
    /**
     * Gets the "Memo" element
     */
    java.lang.String getMemo();
    
    /**
     * Gets (as xml) the "Memo" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetMemo();
    
    /**
     * True if has "Memo" element
     */
    boolean isSetMemo();
    
    /**
     * Sets the "Memo" element
     */
    void setMemo(java.lang.String memo);
    
    /**
     * Sets (as xml) the "Memo" element
     */
    void xsetMemo(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type memo);
    
    /**
     * Unsets the "Memo" element
     */
    void unsetMemo();
    
    /**
     * An XML CardPartyIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq$CardPartyIdent.
     */
    public interface CardPartyIdent extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardPartyIdent.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sBB749DA495C1D2486B97D9BB0E8EAAE9").resolveHandle("cardpartyidentb813elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq.CardPartyIdent newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq.CardPartyIdent) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq.CardPartyIdent newInstance() {
              return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq.CardPartyIdent) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq.CardPartyIdent newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq.CardPartyIdent) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
