/*
 * XML Type:  CreditCardPositionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML CreditCardPositionType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface CreditCardPositionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditCardPositionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("creditcardpositiontype5feftype");
    
    /**
     * Gets the "CardIdent" element
     */
    java.lang.String getCardIdent();
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardIdent();
    
    /**
     * Sets the "CardIdent" element
     */
    void setCardIdent(java.lang.String cardIdent);
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    void xsetCardIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardIdent);
    
    /**
     * Gets the "SemaIdent" element
     */
    java.lang.String getSemaIdent();
    
    /**
     * Gets (as xml) the "SemaIdent" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent xgetSemaIdent();
    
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
    void xsetSemaIdent(com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent semaIdent);
    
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
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetCardHolderName();
    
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
    void xsetCardHolderName(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type cardHolderName);
    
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
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType xgetExpDt();
    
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
    void xsetExpDt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType expDt);
    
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
     * Gets the "CardStatusDesc" element
     */
    java.lang.String getCardStatusDesc();
    
    /**
     * Gets (as xml) the "CardStatusDesc" element
     */
    org.apache.xmlbeans.XmlString xgetCardStatusDesc();
    
    /**
     * True if has "CardStatusDesc" element
     */
    boolean isSetCardStatusDesc();
    
    /**
     * Sets the "CardStatusDesc" element
     */
    void setCardStatusDesc(java.lang.String cardStatusDesc);
    
    /**
     * Sets (as xml) the "CardStatusDesc" element
     */
    void xsetCardStatusDesc(org.apache.xmlbeans.XmlString cardStatusDesc);
    
    /**
     * Unsets the "CardStatusDesc" element
     */
    void unsetCardStatusDesc();
    
    /**
     * Gets the "TotalLimit" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalLimit();
    
    /**
     * True if has "TotalLimit" element
     */
    boolean isSetTotalLimit();
    
    /**
     * Sets the "TotalLimit" element
     */
    void setTotalLimit(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalLimit);
    
    /**
     * Appends and returns a new empty "TotalLimit" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalLimit();
    
    /**
     * Unsets the "TotalLimit" element
     */
    void unsetTotalLimit();
    
    /**
     * Gets the "OwnerParty" element
     */
    java.lang.String getOwnerParty();
    
    /**
     * Gets (as xml) the "OwnerParty" element
     */
    com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType xgetOwnerParty();
    
    /**
     * True if has "OwnerParty" element
     */
    boolean isSetOwnerParty();
    
    /**
     * Sets the "OwnerParty" element
     */
    void setOwnerParty(java.lang.String ownerParty);
    
    /**
     * Sets (as xml) the "OwnerParty" element
     */
    void xsetOwnerParty(com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType ownerParty);
    
    /**
     * Unsets the "OwnerParty" element
     */
    void unsetOwnerParty();
    
    /**
     * Gets the "CardType" element
     */
    java.lang.String getCardType();
    
    /**
     * Gets (as xml) the "CardType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.CardListTypeEnumType xgetCardType();
    
    /**
     * True if has "CardType" element
     */
    boolean isSetCardType();
    
    /**
     * Sets the "CardType" element
     */
    void setCardType(java.lang.String cardType);
    
    /**
     * Sets (as xml) the "CardType" element
     */
    void xsetCardType(com.cibeg.www.esb.common.v7_0.enums.CardListTypeEnumType cardType);
    
    /**
     * Unsets the "CardType" element
     */
    void unsetCardType();
    
    /**
     * Gets the "CredAcct" element
     */
    java.lang.String getCredAcct();
    
    /**
     * Gets (as xml) the "CredAcct" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCredAcct();
    
    /**
     * True if has "CredAcct" element
     */
    boolean isSetCredAcct();
    
    /**
     * Sets the "CredAcct" element
     */
    void setCredAcct(java.lang.String credAcct);
    
    /**
     * Sets (as xml) the "CredAcct" element
     */
    void xsetCredAcct(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type credAcct);
    
    /**
     * Unsets the "CredAcct" element
     */
    void unsetCredAcct();
    
    /**
     * Gets the "AvailCred" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getAvailCred();
    
    /**
     * True if has "AvailCred" element
     */
    boolean isSetAvailCred();
    
    /**
     * Sets the "AvailCred" element
     */
    void setAvailCred(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType availCred);
    
    /**
     * Appends and returns a new empty "AvailCred" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewAvailCred();
    
    /**
     * Unsets the "AvailCred" element
     */
    void unsetAvailCred();
    
    /**
     * Gets array of all "CardBal" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] getCardBalArray();
    
    /**
     * Gets ith "CardBal" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType getCardBalArray(int i);
    
    /**
     * Returns number of "CardBal" element
     */
    int sizeOfCardBalArray();
    
    /**
     * Sets array of all "CardBal" element
     */
    void setCardBalArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] cardBalArray);
    
    /**
     * Sets ith "CardBal" element
     */
    void setCardBalArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType cardBal);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardBal" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType insertNewCardBal(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardBal" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType addNewCardBal();
    
    /**
     * Removes the ith "CardBal" element
     */
    void removeCardBal(int i);
    
    /**
     * Gets the "MaskedCardNum" element
     */
    java.lang.String getMaskedCardNum();
    
    /**
     * Gets (as xml) the "MaskedCardNum" element
     */
    org.apache.xmlbeans.XmlString xgetMaskedCardNum();
    
    /**
     * True if has "MaskedCardNum" element
     */
    boolean isSetMaskedCardNum();
    
    /**
     * Sets the "MaskedCardNum" element
     */
    void setMaskedCardNum(java.lang.String maskedCardNum);
    
    /**
     * Sets (as xml) the "MaskedCardNum" element
     */
    void xsetMaskedCardNum(org.apache.xmlbeans.XmlString maskedCardNum);
    
    /**
     * Unsets the "MaskedCardNum" element
     */
    void unsetMaskedCardNum();
    
    /**
     * Gets the "CardKey" element
     */
    java.lang.String getCardKey();
    
    /**
     * Gets (as xml) the "CardKey" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC18Type xgetCardKey();
    
    /**
     * True if has "CardKey" element
     */
    boolean isSetCardKey();
    
    /**
     * Sets the "CardKey" element
     */
    void setCardKey(java.lang.String cardKey);
    
    /**
     * Sets (as xml) the "CardKey" element
     */
    void xsetCardKey(com.cibeg.www.esb.common.v7_0.simpletypes.NC18Type cardKey);
    
    /**
     * Unsets the "CardKey" element
     */
    void unsetCardKey();
    
    /**
     * Gets the "CurrentBalance" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getCurrentBalance();
    
    /**
     * True if has "CurrentBalance" element
     */
    boolean isSetCurrentBalance();
    
    /**
     * Sets the "CurrentBalance" element
     */
    void setCurrentBalance(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType currentBalance);
    
    /**
     * Appends and returns a new empty "CurrentBalance" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewCurrentBalance();
    
    /**
     * Unsets the "CurrentBalance" element
     */
    void unsetCurrentBalance();
    
    /**
     * Gets the "DCFlag" element
     */
    java.lang.String getDCFlag();
    
    /**
     * Gets (as xml) the "DCFlag" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetDCFlag();
    
    /**
     * True if has "DCFlag" element
     */
    boolean isSetDCFlag();
    
    /**
     * Sets the "DCFlag" element
     */
    void setDCFlag(java.lang.String dcFlag);
    
    /**
     * Sets (as xml) the "DCFlag" element
     */
    void xsetDCFlag(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type dcFlag);
    
    /**
     * Unsets the "DCFlag" element
     */
    void unsetDCFlag();
    
    /**
     * Gets the "AuthorisedBalance" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getAuthorisedBalance();
    
    /**
     * True if has "AuthorisedBalance" element
     */
    boolean isSetAuthorisedBalance();
    
    /**
     * Sets the "AuthorisedBalance" element
     */
    void setAuthorisedBalance(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType authorisedBalance);
    
    /**
     * Appends and returns a new empty "AuthorisedBalance" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewAuthorisedBalance();
    
    /**
     * Unsets the "AuthorisedBalance" element
     */
    void unsetAuthorisedBalance();
    
    /**
     * Gets the "EmbossingName" element
     */
    java.lang.String getEmbossingName();
    
    /**
     * Gets (as xml) the "EmbossingName" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetEmbossingName();
    
    /**
     * True if has "EmbossingName" element
     */
    boolean isSetEmbossingName();
    
    /**
     * Sets the "EmbossingName" element
     */
    void setEmbossingName(java.lang.String embossingName);
    
    /**
     * Sets (as xml) the "EmbossingName" element
     */
    void xsetEmbossingName(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type embossingName);
    
    /**
     * Unsets the "EmbossingName" element
     */
    void unsetEmbossingName();
    
    /**
     * Gets the "DirectDebitAccount" element
     */
    java.lang.String getDirectDebitAccount();
    
    /**
     * Gets (as xml) the "DirectDebitAccount" element
     */
    org.apache.xmlbeans.XmlString xgetDirectDebitAccount();
    
    /**
     * True if has "DirectDebitAccount" element
     */
    boolean isSetDirectDebitAccount();
    
    /**
     * Sets the "DirectDebitAccount" element
     */
    void setDirectDebitAccount(java.lang.String directDebitAccount);
    
    /**
     * Sets (as xml) the "DirectDebitAccount" element
     */
    void xsetDirectDebitAccount(org.apache.xmlbeans.XmlString directDebitAccount);
    
    /**
     * Unsets the "DirectDebitAccount" element
     */
    void unsetDirectDebitAccount();
    
    /**
     * Gets the "DirectDebitPercentage" element
     */
    java.lang.String getDirectDebitPercentage();
    
    /**
     * Gets (as xml) the "DirectDebitPercentage" element
     */
    org.apache.xmlbeans.XmlString xgetDirectDebitPercentage();
    
    /**
     * True if has "DirectDebitPercentage" element
     */
    boolean isSetDirectDebitPercentage();
    
    /**
     * Sets the "DirectDebitPercentage" element
     */
    void setDirectDebitPercentage(java.lang.String directDebitPercentage);
    
    /**
     * Sets (as xml) the "DirectDebitPercentage" element
     */
    void xsetDirectDebitPercentage(org.apache.xmlbeans.XmlString directDebitPercentage);
    
    /**
     * Unsets the "DirectDebitPercentage" element
     */
    void unsetDirectDebitPercentage();
    
    /**
     * An XML SemaIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType$SemaIdent.
     */
    public interface SemaIdent extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SemaIdent.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("semaidentb2a9elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
