/*
 * XML Type:  DebitCardsPositiontype
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML DebitCardsPositiontype(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface DebitCardsPositiontype extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DebitCardsPositiontype.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("debitcardspositiontypea07dtype");
    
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
     * Gets the "CardHoldername" element
     */
    java.lang.String getCardHoldername();
    
    /**
     * Gets (as xml) the "CardHoldername" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetCardHoldername();
    
    /**
     * True if has "CardHoldername" element
     */
    boolean isSetCardHoldername();
    
    /**
     * Sets the "CardHoldername" element
     */
    void setCardHoldername(java.lang.String cardHoldername);
    
    /**
     * Sets (as xml) the "CardHoldername" element
     */
    void xsetCardHoldername(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type cardHoldername);
    
    /**
     * Unsets the "CardHoldername" element
     */
    void unsetCardHoldername();
    
    /**
     * Gets the "CardType" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType.Enum getCardType();
    
    /**
     * Gets (as xml) the "CardType" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType xgetCardType();
    
    /**
     * True if has "CardType" element
     */
    boolean isSetCardType();
    
    /**
     * Sets the "CardType" element
     */
    void setCardType(com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType.Enum cardType);
    
    /**
     * Sets (as xml) the "CardType" element
     */
    void xsetCardType(com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType cardType);
    
    /**
     * Unsets the "CardType" element
     */
    void unsetCardType();
    
    /**
     * Gets the "ProductCode" element
     */
    java.lang.String getProductCode();
    
    /**
     * Gets (as xml) the "ProductCode" element
     */
    org.apache.xmlbeans.XmlString xgetProductCode();
    
    /**
     * True if has "ProductCode" element
     */
    boolean isSetProductCode();
    
    /**
     * Sets the "ProductCode" element
     */
    void setProductCode(java.lang.String productCode);
    
    /**
     * Sets (as xml) the "ProductCode" element
     */
    void xsetProductCode(org.apache.xmlbeans.XmlString productCode);
    
    /**
     * Unsets the "ProductCode" element
     */
    void unsetProductCode();
    
    /**
     * Gets the "ProductDescription" element
     */
    java.lang.String getProductDescription();
    
    /**
     * Gets (as xml) the "ProductDescription" element
     */
    org.apache.xmlbeans.XmlString xgetProductDescription();
    
    /**
     * True if has "ProductDescription" element
     */
    boolean isSetProductDescription();
    
    /**
     * Sets the "ProductDescription" element
     */
    void setProductDescription(java.lang.String productDescription);
    
    /**
     * Sets (as xml) the "ProductDescription" element
     */
    void xsetProductDescription(org.apache.xmlbeans.XmlString productDescription);
    
    /**
     * Unsets the "ProductDescription" element
     */
    void unsetProductDescription();
    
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
     * Gets the "ActivationDt" element
     */
    java.util.Calendar getActivationDt();
    
    /**
     * Gets (as xml) the "ActivationDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetActivationDt();
    
    /**
     * True if has "ActivationDt" element
     */
    boolean isSetActivationDt();
    
    /**
     * Sets the "ActivationDt" element
     */
    void setActivationDt(java.util.Calendar activationDt);
    
    /**
     * Sets (as xml) the "ActivationDt" element
     */
    void xsetActivationDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType activationDt);
    
    /**
     * Unsets the "ActivationDt" element
     */
    void unsetActivationDt();
    
    /**
     * Gets the "ActivationUsr" element
     */
    java.lang.String getActivationUsr();
    
    /**
     * Gets (as xml) the "ActivationUsr" element
     */
    org.apache.xmlbeans.XmlString xgetActivationUsr();
    
    /**
     * True if has "ActivationUsr" element
     */
    boolean isSetActivationUsr();
    
    /**
     * Sets the "ActivationUsr" element
     */
    void setActivationUsr(java.lang.String activationUsr);
    
    /**
     * Sets (as xml) the "ActivationUsr" element
     */
    void xsetActivationUsr(org.apache.xmlbeans.XmlString activationUsr);
    
    /**
     * Unsets the "ActivationUsr" element
     */
    void unsetActivationUsr();
    
    /**
     * Gets the "ActivationInd" element
     */
    java.lang.String getActivationInd();
    
    /**
     * Gets (as xml) the "ActivationInd" element
     */
    org.apache.xmlbeans.XmlString xgetActivationInd();
    
    /**
     * True if has "ActivationInd" element
     */
    boolean isSetActivationInd();
    
    /**
     * Sets the "ActivationInd" element
     */
    void setActivationInd(java.lang.String activationInd);
    
    /**
     * Sets (as xml) the "ActivationInd" element
     */
    void xsetActivationInd(org.apache.xmlbeans.XmlString activationInd);
    
    /**
     * Unsets the "ActivationInd" element
     */
    void unsetActivationInd();
    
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
     * Gets the "CurCode" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType getCurCode();
    
    /**
     * True if has "CurCode" element
     */
    boolean isSetCurCode();
    
    /**
     * Sets the "CurCode" element
     */
    void setCurCode(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType curCode);
    
    /**
     * Appends and returns a new empty "CurCode" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType addNewCurCode();
    
    /**
     * Unsets the "CurCode" element
     */
    void unsetCurCode();
    
    /**
     * An XML CardType(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype$CardType.
     */
    public interface CardType extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cardtypee4a7elemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum PREPAID = Enum.forString("Prepaid");
        static final Enum DEBIT = Enum.forString("Debit");
        
        static final int INT_PREPAID = Enum.INT_PREPAID;
        static final int INT_DEBIT = Enum.INT_DEBIT;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype$CardType.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_PREPAID
         * Enum.forString(s); // returns the enum value for a string
         * Enum.forInt(i); // returns the enum value for an int
         * </pre>
         * Enumeration objects are immutable singleton objects that
         * can be compared using == object equality. They have no
         * public constructor. See the constants defined within this
         * class for all the valid values.
         */
        static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase
        {
            /**
             * Returns the enum value for a string, or null if none.
             */
            public static Enum forString(java.lang.String s)
                { return (Enum)table.forString(s); }
            /**
             * Returns the enum value corresponding to an int, or null if none.
             */
            public static Enum forInt(int i)
                { return (Enum)table.forInt(i); }
            
            private Enum(java.lang.String s, int i)
                { super(s, i); }
            
            static final int INT_PREPAID = 1;
            static final int INT_DEBIT = 2;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("Prepaid", INT_PREPAID),
                    new Enum("Debit", INT_DEBIT),
                }
            );
            private static final long serialVersionUID = 1L;
            private java.lang.Object readResolve() { return forInt(intValue()); } 
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype.CardType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.DebitCardsPositiontype) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
