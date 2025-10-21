/*
 * XML Type:  CreditCardSubAccPositionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards;


/**
 * An XML CreditCardSubAccPositionType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public interface CreditCardSubAccPositionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditCardSubAccPositionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("creditcardsubaccpositiontypec56ftype");
    
    /**
     * Gets the "CardAcctIdent" element
     */
    java.lang.String getCardAcctIdent();
    
    /**
     * Gets (as xml) the "CardAcctIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCardAcctIdent();
    
    /**
     * True if has "CardAcctIdent" element
     */
    boolean isSetCardAcctIdent();
    
    /**
     * Sets the "CardAcctIdent" element
     */
    void setCardAcctIdent(java.lang.String cardAcctIdent);
    
    /**
     * Sets (as xml) the "CardAcctIdent" element
     */
    void xsetCardAcctIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cardAcctIdent);
    
    /**
     * Unsets the "CardAcctIdent" element
     */
    void unsetCardAcctIdent();
    
    /**
     * Gets the "CardSubAcctIdent" element
     */
    java.lang.String getCardSubAcctIdent();
    
    /**
     * Gets (as xml) the "CardSubAcctIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCardSubAcctIdent();
    
    /**
     * Sets the "CardSubAcctIdent" element
     */
    void setCardSubAcctIdent(java.lang.String cardSubAcctIdent);
    
    /**
     * Sets (as xml) the "CardSubAcctIdent" element
     */
    void xsetCardSubAcctIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cardSubAcctIdent);
    
    /**
     * Gets the "CardAcctPriority" element
     */
    long getCardAcctPriority();
    
    /**
     * Gets (as xml) the "CardAcctPriority" element
     */
    org.apache.xmlbeans.XmlLong xgetCardAcctPriority();
    
    /**
     * True if has "CardAcctPriority" element
     */
    boolean isSetCardAcctPriority();
    
    /**
     * Sets the "CardAcctPriority" element
     */
    void setCardAcctPriority(long cardAcctPriority);
    
    /**
     * Sets (as xml) the "CardAcctPriority" element
     */
    void xsetCardAcctPriority(org.apache.xmlbeans.XmlLong cardAcctPriority);
    
    /**
     * Unsets the "CardAcctPriority" element
     */
    void unsetCardAcctPriority();
    
    /**
     * Gets the "SubAcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType getSubAcctBal();
    
    /**
     * True if has "SubAcctBal" element
     */
    boolean isSetSubAcctBal();
    
    /**
     * Sets the "SubAcctBal" element
     */
    void setSubAcctBal(com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType subAcctBal);
    
    /**
     * Appends and returns a new empty "SubAcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType addNewSubAcctBal();
    
    /**
     * Unsets the "SubAcctBal" element
     */
    void unsetSubAcctBal();
    
    /**
     * Gets the "SubAcctType" element
     */
    java.lang.String getSubAcctType();
    
    /**
     * Gets (as xml) the "SubAcctType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.SubAcctTypeEnumType xgetSubAcctType();
    
    /**
     * True if has "SubAcctType" element
     */
    boolean isSetSubAcctType();
    
    /**
     * Sets the "SubAcctType" element
     */
    void setSubAcctType(java.lang.String subAcctType);
    
    /**
     * Sets (as xml) the "SubAcctType" element
     */
    void xsetSubAcctType(com.cibeg.www.esb.common.v6_0.enums.SubAcctTypeEnumType subAcctType);
    
    /**
     * Unsets the "SubAcctType" element
     */
    void unsetSubAcctType();
    
    /**
     * Gets the "DebitCredit" element
     */
    com.cibeg.www.esb.common.v6_0.enums.DebitCreditEnumType.Enum getDebitCredit();
    
    /**
     * Gets (as xml) the "DebitCredit" element
     */
    com.cibeg.www.esb.common.v6_0.enums.DebitCreditEnumType xgetDebitCredit();
    
    /**
     * True if has "DebitCredit" element
     */
    boolean isSetDebitCredit();
    
    /**
     * Sets the "DebitCredit" element
     */
    void setDebitCredit(com.cibeg.www.esb.common.v6_0.enums.DebitCreditEnumType.Enum debitCredit);
    
    /**
     * Sets (as xml) the "DebitCredit" element
     */
    void xsetDebitCredit(com.cibeg.www.esb.common.v6_0.enums.DebitCreditEnumType debitCredit);
    
    /**
     * Unsets the "DebitCredit" element
     */
    void unsetDebitCredit();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CreditCardSubAccPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
